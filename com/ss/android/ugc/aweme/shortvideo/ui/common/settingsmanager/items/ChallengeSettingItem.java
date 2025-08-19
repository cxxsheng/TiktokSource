package com.ss.android.ugc.aweme.shortvideo.ui.common.settingsmanager.items;

import X.C0T04;
import X.C0TA2;
import X.C0TA9;
import X.C0TAI;
import X.C0TB8;
import X.C0TDI;
import X.C0TEX;
import X.C0TEZ;
import X.C0TMB;
import X.C718210Rzc;
import X.C746790TBa;
import X.C746990TBu;
import X.C747580TEb;
import X.C748050TFw;
import X.InterfaceC746800TBb;
import com.bytedance.als.LogicComponent;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.publish.settings.PublishSettingName;
import com.ss.android.ugc.aweme.publish.settingsmanager.bean.DisplayPosition;
import com.ss.android.ugc.aweme.publish.settingsmanager.bean.SettingGroup;
import com.ss.android.ugc.aweme.publish.settingsmanager.monitor.SettingUseDataMonitor;
import com.ss.android.ugc.aweme.shortvideo.AVChallenge;
import com.ss.android.ugc.aweme.shortvideo.BaseShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.publish.PublishFlashStickerHelper;
import com.ss.android.ugc.aweme.shortvideo.ui.common.settingsmanager.items.base.BasePublishSwitchSettingItem;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.jvm.internal.ALambdaS849S0100000_18;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes11.dex */
public final class ChallengeSettingItem extends BasePublishSwitchSettingItem<InterfaceC746800TBb> implements InterfaceC746800TBb {
    public final Lazy LJIIL;
    public final C0TA9 LJIILIIL;
    public final ChallengeSettingItem LJIILJJIL;
    public final C746790TBa LJIILL;
    public final C0TAI LJIILLIIL;

    @Override // com.ss.android.ugc.aweme.publish.settingsmanager.items.base.BasePublishSettingItem
    public final C0TA2 LJIIZILJ() {
        return this.LJIILJJIL;
    }

    @Override // com.ss.android.ugc.aweme.publish.settingsmanager.items.base.BasePublishSettingItem
    public final C0TA9 LJIJ() {
        return this.LJIILIIL;
    }

    @Override // com.ss.android.ugc.aweme.publish.settingsmanager.items.base.BasePublishSettingItem
    public final C0TAI LJIJI() {
        return this.LJIILLIIL;
    }

    @Override // com.ss.android.ugc.aweme.publish.settingsmanager.items.base.BasePublishSettingItem
    public final SettingUseDataMonitor LJIJJ() {
        return this.LJIILL;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.aweme.shortvideo.ui.common.settingsmanager.items.base.BasePublishSwitchSettingItem
    public final C0TEX LJJIIJ() {
        boolean z = false;
        return new C0TEX(new C746990TBu(R.drawable.__res_0x7f082a1d), new C0TEZ(new C747580TEb(""), null, 6), null, 0 == true ? 1 : 0, z, new C747580TEb(""), z, 76);
    }

    @Override // com.ss.android.ugc.aweme.publish.settingsmanager.items.base.BasePublishSettingItem
    public final void LJJ(LogicComponent pageLifecycleOwner) {
        Intrinsics.checkNotNullParameter(pageLifecycleOwner, "pageLifecycleOwner");
        LJJIFFI();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v4, types: [X.0TBa] */
    public ChallengeSettingItem(C0TDI params) {
        super(params);
        Intrinsics.checkNotNullParameter(params, "params");
        this.LJIIL = LazyKt__LazyJVMKt.lazy(new ALambdaS849S0100000_18(this, 261));
        this.LJIILIIL = new C0TA9(PublishSettingName.CHALLENGE_SETTING, new C0TB8() { // from class: X.0TBO
            {
                SettingGroup settingGroup = SettingGroup.DEFAULT;
            }
        });
        this.LJIILJJIL = this;
        this.LJIILL = new SettingUseDataMonitor() { // from class: X.0TBa
            @Override // com.ss.android.ugc.aweme.publish.settingsmanager.monitor.SettingUseDataMonitor
            public final boolean LIZIZ() {
                return false;
            }

            @Override // com.ss.android.ugc.aweme.publish.settingsmanager.monitor.SettingUseDataMonitor
            public final Pair<Boolean, String> LIZ() {
                return TuplesKt.to(Boolean.valueOf(this.LIZLLL.LJJIIJZLJL().LJ), null);
            }
        };
        this.LJIILLIIL = new C0TAI();
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.ui.common.settingsmanager.items.base.BasePublishSwitchSettingItem
    public final boolean LJJIIZ(DisplayPosition position, boolean z) {
        Intrinsics.checkNotNullParameter(position, "position");
        PublishFlashStickerHelper.LIZ.getClass();
        PublishFlashStickerHelper.LIZJ = z;
        C0TMB c0tmb = (C0TMB) this.LJIIL.getValue();
        if (c0tmb != null) {
            c0tmb.k41();
        }
        PublishFlashStickerHelper.LJII(C718210Rzc.LIZ(this.LIZ));
        return true;
    }

    @Override // X.InterfaceC746800TBb
    public final void LJI(AVChallenge challenge, boolean z) {
        Intrinsics.checkNotNullParameter(challenge, "challenge");
        PublishFlashStickerHelper publishFlashStickerHelper = PublishFlashStickerHelper.LIZ;
        BaseShortVideoContext baseShortVideoContextLIZ = C718210Rzc.LIZ(this.LIZ);
        String str = challenge.challengeName;
        publishFlashStickerHelper.getClass();
        if (!PublishFlashStickerHelper.LIZJ(baseShortVideoContextLIZ, str) || Intrinsics.areEqual(this.LIZLLL.LIZIZ.getValue(), Boolean.TRUE)) {
            return;
        }
        boolean z2 = false;
        if (C0T04.LIZ()) {
            z2 = C748050TFw.LIZIZ.getBoolean("PUBLISH_FLASH_STICKERS_BTN_STATUS", false);
        }
        PublishFlashStickerHelper.LIZIZ = challenge;
        publishFlashStickerHelper.getClass();
        PublishFlashStickerHelper.LIZJ = z2;
        C0TMB c0tmb = (C0TMB) this.LJIIL.getValue();
        if (c0tmb != null) {
            c0tmb.k41();
        }
        PublishFlashStickerHelper.LIZLLL = z;
        PublishFlashStickerHelper.LJIIIIZZ(C718210Rzc.LIZ(this.LIZ));
        StringBuilder sb = StringBuilderCache.get();
        sb.append("加入挑战 · ");
        sb.append(challenge.getChallengeName());
        BasePublishSwitchSettingItem.LJJIII(this, new C0TEZ(new C747580TEb(StringBuilderCache.release(sb)), null, 6), z2, null, 109);
        LJJII();
    }
}
