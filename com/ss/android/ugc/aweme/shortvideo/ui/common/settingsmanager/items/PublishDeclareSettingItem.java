package com.ss.android.ugc.aweme.shortvideo.ui.common.settingsmanager.items;

import X.C0T64;
import X.C0TA2;
import X.C0TA9;
import X.C0TB4;
import X.C0TB8;
import X.C0TDI;
import X.C0TEY;
import X.C718210Rzc;
import androidx.fragment.app.FragmentManager;
import com.bytedance.als.LogicComponent;
import com.ss.android.ugc.aweme.publish.settings.PublishSettingName;
import com.ss.android.ugc.aweme.publish.settingsmanager.apimanager.PageApi;
import com.ss.android.ugc.aweme.publish.settingsmanager.bean.DisplayPosition;
import com.ss.android.ugc.aweme.publish.settingsmanager.bean.SettingGroup;
import com.ss.android.ugc.aweme.publish.settingsmanager.monitor.SettingUseDataMonitor;
import com.ss.android.ugc.aweme.shortvideo.BaseShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.publish.PublishDeclareModel;
import com.ss.android.ugc.aweme.shortvideo.ui.UserAutonomyStatementDialog;
import com.ss.android.ugc.aweme.shortvideo.ui.common.settingsmanager.items.base.BasePublishButtonSettingItem;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallResult;
import com.ss.aweme.paas.CallScope;
import com.ss.ugc.aweme.creative.PublishDeclareItem;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.jvm.internal.ALambdaS902S0100000_18;
import kotlin.jvm.internal.ALambdaS955S0100000_18;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes11.dex */
public final class PublishDeclareSettingItem extends BasePublishButtonSettingItem<Object> implements C0TA2 {
    public PublishDeclareModel LJIILJJIL;
    public final C0TA9 LJIILL;
    public final PublishDeclareSettingItem LJIILLIIL;
    public final C0T64 LJIIZILJ;

    @Override // com.ss.android.ugc.aweme.publish.settingsmanager.items.base.BasePublishSettingItem
    public final C0TA2 LJIIZILJ() {
        return this.LJIILLIIL;
    }

    @Override // com.ss.android.ugc.aweme.publish.settingsmanager.items.base.BasePublishSettingItem
    public final C0TA9 LJIJ() {
        return this.LJIILL;
    }

    @Override // com.ss.android.ugc.aweme.publish.settingsmanager.items.base.BasePublishSettingItem
    public final SettingUseDataMonitor LJIJJ() {
        return this.LJIIZILJ;
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.ui.common.settingsmanager.items.base.BasePublishButtonSettingItem
    public final C0TEY LJJIIJZLJL() {
        return LJJIJIIJI();
    }

    /* JADX WARN: Removed duplicated region for block: B:37:0x0094 A[PHI: r4
      0x0094: PHI (r4v2 X.0TEZ) = (r4v1 X.0TEZ), (r4v4 X.0TEZ) binds: [B:35:0x0091, B:24:0x006b] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final X.C0TEY LJJIJIIJI() {
        /*
            Method dump skipped, instructions count: 259
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.shortvideo.ui.common.settingsmanager.items.PublishDeclareSettingItem.LJJIJIIJI():X.0TEY");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v2, types: [X.0T64] */
    public PublishDeclareSettingItem(C0TDI params) {
        super(params);
        Intrinsics.checkNotNullParameter(params, "params");
        this.LJIILL = new C0TA9(PublishSettingName.PUBLISH_DECLARE, new C0TB8() { // from class: X.0TBG
            {
                SettingGroup settingGroup = SettingGroup.AREA_2;
            }
        });
        this.LJIILLIIL = this;
        this.LJIIZILJ = new SettingUseDataMonitor() { // from class: X.0T64
            @Override // com.ss.android.ugc.aweme.publish.settingsmanager.monitor.SettingUseDataMonitor
            public final boolean LIZIZ() {
                PublishDeclareItem publishDeclareItem = this.LIZLLL.LIZ.getPublishModel().getPublishDeclareItem();
                if (publishDeclareItem != null && publishDeclareItem.getSelectedIndex() > 0) {
                    return true;
                }
                return false;
            }

            @Override // com.ss.android.ugc.aweme.publish.settingsmanager.monitor.SettingUseDataMonitor
            public final Pair<Boolean, String> LIZ() {
                boolean z;
                String text;
                PublishDeclareItem publishDeclareItem = this.LIZLLL.LIZ.getPublishModel().getPublishDeclareItem();
                if (publishDeclareItem != null && publishDeclareItem.getSelectedIndex() > 0) {
                    z = true;
                } else {
                    z = false;
                }
                Boolean boolValueOf = Boolean.valueOf(z);
                PublishDeclareItem publishDeclareItem2 = this.LIZLLL.LIZ.getPublishModel().getPublishDeclareItem();
                if (publishDeclareItem2 != null) {
                    text = publishDeclareItem2.getText();
                } else {
                    text = null;
                }
                return TuplesKt.to(boolValueOf, text);
            }
        };
    }

    /* JADX WARN: Type inference failed for: r0v6, types: [T, kotlin.Unit] */
    @Override // com.ss.android.ugc.aweme.publish.settingsmanager.items.base.BasePublishSettingItem
    public final void LJJ(LogicComponent pageLifecycleOwner) {
        Intrinsics.checkNotNullParameter(pageLifecycleOwner, "pageLifecycleOwner");
        LJJIFFI();
        ALambdaS902S0100000_18 aLambdaS902S0100000_18 = new ALambdaS902S0100000_18(this, 356);
        if (C0TB4.LIZ == null) {
            C0TB4.LIZIZ(aLambdaS902S0100000_18);
            return;
        }
        if (C0TB4.LIZIZ) {
            aLambdaS902S0100000_18.invoke(null);
            return;
        }
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            CallResult callResult = callScope.getCallResult();
            aLambdaS902S0100000_18.invoke(C0TB4.LIZ);
            callResult.value = Unit.INSTANCE;
        }
        callScope.getCallResult();
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.ui.common.settingsmanager.items.base.BasePublishButtonSettingItem
    public final void LJJIIZI(DisplayPosition position, int i) {
        String str;
        Intrinsics.checkNotNullParameter(position, "position");
        UserAutonomyStatementDialog.Companion companion = UserAutonomyStatementDialog.Companion;
        FragmentManager supportFragmentManager = this.LIZIZ.getActivity().getSupportFragmentManager();
        BaseShortVideoContext baseShortVideoContextLIZ = C718210Rzc.LIZ(this.LIZ);
        PublishDeclareModel publishDeclareModel = this.LJIILJJIL;
        Intrinsics.checkNotNull(publishDeclareModel);
        if (position == DisplayPosition.PUBLISH_EXTEND_AREA) {
            str = "video_post_page";
        } else if (this.LIZIZ.getPageType() == PageApi.PageType.PUBLISH_PAGE) {
            str = "video_post_page_high";
        } else {
            str = "video_edit_page_high";
        }
        ALambdaS955S0100000_18 aLambdaS955S0100000_18 = new ALambdaS955S0100000_18(this, 15);
        companion.getClass();
        UserAutonomyStatementDialog.Companion.LIZ(supportFragmentManager, baseShortVideoContextLIZ, publishDeclareModel, str, aLambdaS955S0100000_18);
    }
}
