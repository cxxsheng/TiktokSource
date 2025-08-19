package com.ss.android.ugc.aweme.sharefeed.quick.presenter;

import X.AbstractC1082920eB5;
import X.C1082940eB7;
import X.C1085200eEl;
import X.C1HEQ;
import X.InterfaceC1081140e8D;
import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.widget.ImageView;
import android.widget.TextView;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeExtensionsKt;
import com.ss.android.ugc.aweme.feed.model.Video;
import com.ss.android.ugc.aweme.feed.multi_device_resume.ab.MultiDeviceResumeExperiment;
import com.ss.android.ugc.aweme.feed.multi_device_resume.data.MultiDeviceResumeManager;
import com.ss.android.ugc.aweme.feed.multi_device_resume.utils.MultiDeviceResumeUtils;
import com.ss.android.ugc.aweme.pad_api.common.IPadCommonServiceDelegate;
import com.ss.android.ugc.aweme.sharePlatformApi.ChannelKey;
import com.ss.android.ugc.aweme.shareplatform.root.ShareChannelModel;
import com.ss.android.ugc.aweme.sharer.panelmodel.base.ChannelItem;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import com.ss.android.ugc.aweme.sharer.ui.SheetAction;
import com.ss.android.ugc.aweme.sharer.ui.utils.ExtraKey;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS855S0100000_24;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public final class MultiDeviceResumeModel extends ShareChannelModel {
    public final ChannelKey u = ChannelKey.multiDeviceResume;
    public final int v = 3;
    public final Lazy w = LazyKt__LazyJVMKt.lazy(new ALambdaS855S0100000_24(this, 718));

    @Override // X.AbstractC1069140dor
    public final InterfaceC1081140e8D LJIIJ() {
        return this.u;
    }

    @Override // X.AbstractC1069140dor
    public final Class<? extends ChannelItem> LJIILIIL() {
        return MultiDeviceResumeItem.class;
    }

    @Override // com.ss.android.ugc.aweme.shareplatform.root.ShareChannelModel
    public final int LJIIZILJ() {
        return this.v;
    }

    @Override // X.InterfaceC1088310eJm
    public final C1HEQ getIcon() {
        return new C1HEQ(R.drawable.__res_0x7f0859df, R.drawable.__res_0x7f0859e0);
    }

    @Override // com.ss.android.ugc.aweme.shareplatform.root.ShareChannelModel, X.InterfaceC1088310eJm
    public final C1HEQ LIZLLL() {
        return new C1HEQ("default", R.drawable.__res_0x7f082d4d, R.color.__res_0x7f0601ae, R.color.__res_0x7f0601ad);
    }

    @Override // com.ss.android.ugc.aweme.shareplatform.root.ShareChannelModel
    public final C1HEQ LJIJJ() {
        return new C1HEQ("default", R.drawable.__res_0x7f082d4c, R.color.__res_0x7f06028a, R.color.__res_0x7f060289);
    }

    @Override // X.AbstractC1069140dor
    public final boolean LJI() {
        C1082940eB7 c1082940eB7;
        Bundle extras;
        AbstractC1082920eB5 abstractC1082920eB5 = this.p;
        String string = null;
        if ((abstractC1082920eB5 instanceof C1082940eB7) && (c1082940eB7 = (C1082940eB7) abstractC1082920eB5) != null) {
            SharePackage sharePackageLJJ = LJJ();
            if (sharePackageLJJ != null && (extras = sharePackageLJJ.getExtras()) != null) {
                string = extras.getString(ExtraKey.enterFrom.getValue(), "");
            }
            return MultiDeviceResumeManager.LJI(c1082940eB7.LJIIIIZZ(), string, ((Boolean) this.w.getValue()).booleanValue());
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.shareplatform.root.ShareChannelModel
    public final SheetAction LJIILL() {
        C1082940eB7 c1082940eB7;
        AbstractC1082920eB5 abstractC1082920eB5 = this.p;
        final Aweme awemeLJIIIIZZ = null;
        if ((abstractC1082920eB5 instanceof C1082940eB7) && (c1082940eB7 = (C1082940eB7) abstractC1082920eB5) != null) {
            awemeLJIIIIZZ = c1082940eB7.LJIIIIZZ();
        }
        final boolean zBooleanValue = ((Boolean) this.w.getValue()).booleanValue();
        return new SheetAction(awemeLJIIIIZZ, zBooleanValue) { // from class: X.0e7m
            public final Aweme a;
            public final boolean b;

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
                return R.drawable.__res_0x7f082d4e;
            }

            @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
            public final String labelText() {
                return "";
            }

            @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
            public final int thinIconId() {
                return R.drawable.__res_0x7f082d4e;
            }

            @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
            public final String key() {
                return ChannelKey.multiDeviceResume.getValue();
            }

            @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
            public final int labelId() {
                if (IPadCommonServiceDelegate.INSTANCE.isPad()) {
                    return R.string.__res_0x7f111c0e;
                }
                return R.string.__res_0x7f111c08;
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
                this.a = awemeLJIIIIZZ;
                this.b = zBooleanValue;
            }

            @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
            public final void execute(Context context, SharePackage sharePackage) {
                Integer numValueOf;
                String str;
                String string;
                String strLIZJ;
                String videoId;
                Activity topActivity;
                Video video;
                Integer num;
                Intrinsics.checkNotNullParameter(context, "context");
                Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
                if (this.b) {
                    numValueOf = Integer.valueOf(MultiDeviceResumeExperiment.LIZIZ(true));
                } else {
                    numValueOf = null;
                }
                MultiDeviceResumeManager.LIZLLL(this.a, 1, numValueOf, null);
                String string2 = sharePackage.getExtras().getString(ExtraKey.enterFrom.getValue(), "");
                Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
                Aweme aweme = this.a;
                int iIntValue = 0;
                if (aweme != null && aweme.isLive()) {
                    str = "live";
                } else {
                    str = UGCMonitor.TYPE_VIDEO;
                }
                String string3 = sharePackage.getExtras().getString("previous_page", "");
                Aweme aweme2 = this.a;
                if (aweme2 != null && (num = aweme2.duration) != null) {
                    iIntValue = num.intValue();
                }
                String strValueOf = String.valueOf(iIntValue);
                Aweme aweme3 = this.a;
                if (aweme3 != null) {
                    string = Integer.valueOf(aweme3.getAwemeType()).toString();
                } else {
                    string = null;
                }
                Aweme aweme4 = this.a;
                if (aweme4 != null) {
                    strLIZJ = AwemeExtensionsKt.LIZJ(aweme4);
                } else {
                    strLIZJ = null;
                }
                Aweme aweme5 = this.a;
                if (aweme5 != null && (video = aweme5.getVideo()) != null) {
                    videoId = video.getVideoId();
                } else {
                    videoId = null;
                }
                C1679480thH.LJIILIIL(false, string2, 1, 1, "share_pannel", str, string3, strValueOf, string, strLIZJ, videoId, null);
                Lazy lazy = MultiDeviceResumeUtils.LIZ;
                if (!(context instanceof Activity) || (topActivity = (Activity) context) == null) {
                    topActivity = ActivityStack.getTopActivity();
                }
                MultiDeviceResumeUtils.LJ(topActivity, numValueOf);
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.shareplatform.root.ShareChannelModel
    public final C1085200eEl LJIJJLI() {
        String string;
        if (((Boolean) this.w.getValue()).booleanValue()) {
            string = AppContextManager.INSTANCE.getApplicationContext().getString(MultiDeviceResumeExperiment.LIZ(true));
        } else {
            Lazy lazy = MultiDeviceResumeUtils.LIZ;
            string = AppContextManager.INSTANCE.getApplicationContext().getString(((Number) MultiDeviceResumeExperiment.LJFF.getValue()).intValue());
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        }
        Intrinsics.checkNotNull(string);
        return new C1085200eEl(string);
    }
}
