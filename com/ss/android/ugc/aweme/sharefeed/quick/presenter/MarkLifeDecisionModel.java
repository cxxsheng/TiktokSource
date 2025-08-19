package com.ss.android.ugc.aweme.sharefeed.quick.presenter;

import X.C1081400e8d;
import X.C1085200eEl;
import X.C1HEQ;
import X.InterfaceC1081140e8D;
import android.content.Context;
import android.widget.ImageView;
import android.widget.TextView;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.aweme.hangout.service.HangoutServiceImpl;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.bullet.impl.BulletService;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.framework.services.ServiceManager;
import com.ss.android.ugc.aweme.local_test.LocalTest;
import com.ss.android.ugc.aweme.local_test.LocalTestApi;
import com.ss.android.ugc.aweme.sharePlatformApi.ChannelKey;
import com.ss.android.ugc.aweme.shareplatform.root.ShareChannelModel;
import com.ss.android.ugc.aweme.sharer.panelmodel.base.ChannelItem;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import com.ss.android.ugc.aweme.sharer.ui.SheetAction;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public final class MarkLifeDecisionModel extends ShareChannelModel {
    public final ChannelKey u = ChannelKey.hangoutAndLearningDebugEntry;
    public final int v = 3;

    @Override // X.AbstractC1069140dor
    public final InterfaceC1081140e8D LJIIJ() {
        return this.u;
    }

    @Override // X.AbstractC1069140dor
    public final Class<? extends ChannelItem> LJIILIIL() {
        return MarkLifeDecisionChannelItem.class;
    }

    @Override // com.ss.android.ugc.aweme.shareplatform.root.ShareChannelModel
    public final int LJIIZILJ() {
        return this.v;
    }

    @Override // com.ss.android.ugc.aweme.shareplatform.root.ShareChannelModel
    public final SheetAction LJIILL() {
        final Aweme awemeLIZ = C1081400e8d.LIZ(this);
        return new SheetAction(awemeLIZ) { // from class: X.0eTN
            public final Aweme a;

            @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
            public final boolean badge() {
                return false;
            }

            @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
            public final boolean dismissForDisableAction() {
                return false;
            }

            @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
            public final boolean enable() {
                return true;
            }

            @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
            public final int iconId() {
                return R.drawable.__res_0x7f0859dc;
            }

            @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
            public final int labelId() {
                return R.string.__res_0x7f111c9e;
            }

            @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
            public final String labelText() {
                return "";
            }

            @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
            public final int thinIconId() {
                return R.drawable.__res_0x7f0859dc;
            }

            @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
            public final String key() {
                return ChannelKey.hangoutAndLearningDebugEntry.getValue();
            }

            @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
            public final void setLabel(TextView textView) {
                C0M60.LIZ(this, textView);
            }

            @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
            public final void onFirstVisibleToUser(Context context) {
                Intrinsics.checkNotNullParameter(context, "context");
            }

            @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
            public final void onIconViewAttachedToWindow(ImageView iconView) {
                Intrinsics.checkNotNullParameter(iconView, "iconView");
            }

            {
                Intrinsics.checkNotNullParameter(awemeLIZ, "aweme");
                this.a = awemeLIZ;
            }

            @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
            public final void execute(Context context, SharePackage sharePackage) {
                String str;
                Intrinsics.checkNotNullParameter(context, "context");
                Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
                String aid = this.a.getAid();
                if (aid == null) {
                    return;
                }
                LocalTestApi localTestApi = LocalTest.get();
                boolean zBooleanValue = localTestApi.isHangoutContentMarkOpen().booleanValue();
                String str2 = ProfileManager.VERSION;
                if (!zBooleanValue) {
                    str = "0";
                } else {
                    str = ProfileManager.VERSION;
                }
                if (!localTestApi.isKnowLedgeAuthorMarkOpen().booleanValue()) {
                    str2 = "0";
                }
                BulletService.createIBulletServicebyMonsterPlugin(false).open(context, HangoutServiceImpl.LIZIZ().LJIIJ(str, str2, aid, null));
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.shareplatform.root.ShareChannelModel
    public final C1085200eEl LJIJJLI() {
        return new C1085200eEl(R.string.__res_0x7f111c9e, "default");
    }

    @Override // X.InterfaceC1088310eJm
    public final C1HEQ getIcon() {
        return new C1HEQ("default", R.drawable.__res_0x7f0859db, R.drawable.__res_0x7f0859dc);
    }

    @Override // X.AbstractC1069140dor
    public final boolean LJI() {
        if (!LocalTest.get().isHangoutContentMarkOpen().booleanValue() && !((LocalTestApi) ServiceManager.get().getService(LocalTestApi.class)).isKnowLedgeAuthorMarkOpen().booleanValue()) {
            return false;
        }
        return true;
    }
}
