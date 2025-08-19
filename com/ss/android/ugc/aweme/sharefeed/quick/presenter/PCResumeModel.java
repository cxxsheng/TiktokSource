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
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeExtensionsKt;
import com.ss.android.ugc.aweme.feed.model.Video;
import com.ss.android.ugc.aweme.feed.multi_device_resume.ab.PCResumeSharePanelEntranceExp;
import com.ss.android.ugc.aweme.feed.multi_device_resume.data.MultiDeviceResumeManager;
import com.ss.android.ugc.aweme.pad_api.common.IPadCommonServiceDelegate;
import com.ss.android.ugc.aweme.sharePlatformApi.ChannelKey;
import com.ss.android.ugc.aweme.shareplatform.root.ShareChannelModel;
import com.ss.android.ugc.aweme.sharer.panelmodel.base.ChannelItem;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import com.ss.android.ugc.aweme.sharer.ui.SheetAction;
import com.ss.android.ugc.aweme.sharer.ui.utils.ExtraKey;
import com.ss.android.ugc.aweme.ui.ToastOpt;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public final class PCResumeModel extends ShareChannelModel {
    public final ChannelKey u = ChannelKey.pcResume;
    public final int v = 3;

    @Override // X.AbstractC1069140dor
    public final InterfaceC1081140e8D LJIIJ() {
        return this.u;
    }

    @Override // X.AbstractC1069140dor
    public final Class<? extends ChannelItem> LJIILIIL() {
        return PCResumeItem.class;
    }

    @Override // com.ss.android.ugc.aweme.shareplatform.root.ShareChannelModel
    public final int LJIIZILJ() {
        return this.v;
    }

    @Override // X.InterfaceC1088310eJm
    public final C1HEQ getIcon() {
        return new C1HEQ(R.drawable.__res_0x7f0859e1, R.drawable.__res_0x7f0859e2);
    }

    @Override // com.ss.android.ugc.aweme.shareplatform.root.ShareChannelModel, X.InterfaceC1088310eJm
    public final C1HEQ LIZLLL() {
        return new C1HEQ("default", R.drawable.__res_0x7f082de7, R.color.__res_0x7f0601ae, R.color.__res_0x7f0601ad);
    }

    @Override // com.ss.android.ugc.aweme.shareplatform.root.ShareChannelModel
    public final SheetAction LJIILL() {
        C1082940eB7 c1082940eB7;
        AbstractC1082920eB5 abstractC1082920eB5 = this.p;
        final Aweme awemeLJIIIIZZ = null;
        if ((abstractC1082920eB5 instanceof C1082940eB7) && (c1082940eB7 = (C1082940eB7) abstractC1082920eB5) != null) {
            awemeLJIIIIZZ = c1082940eB7.LJIIIIZZ();
        }
        return new SheetAction(awemeLJIIIIZZ) { // from class: X.0e7l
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
                return R.drawable.__res_0x7f082de6;
            }

            @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
            public final String labelText() {
                return "";
            }

            @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
            public final int thinIconId() {
                return R.drawable.__res_0x7f082de6;
            }

            @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
            public final String key() {
                return ChannelKey.pcResume.getValue();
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

            {
                this.a = awemeLJIIIIZZ;
            }

            @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
            public final void onFirstVisibleToUser(Context context) {
                Intrinsics.checkNotNullParameter(context, "context");
            }

            @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
            public final void onIconViewAttachedToWindow(ImageView iconView) {
                Intrinsics.checkNotNullParameter(iconView, "iconView");
            }

            @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
            public final void execute(Context context, SharePackage sharePackage) {
                boolean z;
                String str;
                int iIntValue;
                String string;
                String strLIZJ;
                String videoId;
                Activity topActivity;
                String string2;
                String aid;
                String requestId;
                Integer num;
                Video video;
                Integer num2;
                Intrinsics.checkNotNullParameter(context, "context");
                Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
                MultiDeviceResumeManager.LIZLLL(this.a, 1, 3, null);
                Bundle extras = sharePackage.getExtras();
                ExtraKey extraKey = ExtraKey.enterFrom;
                String string3 = extras.getString(extraKey.getValue(), "");
                Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
                Aweme aweme = this.a;
                int iIntValue2 = 0;
                if (aweme != null && aweme.isLive()) {
                    z = true;
                } else {
                    z = false;
                }
                String str2 = "live";
                if (z) {
                    str = "live";
                } else {
                    str = UGCMonitor.TYPE_VIDEO;
                }
                String string4 = sharePackage.getExtras().getString("previous_page", "");
                Aweme aweme2 = this.a;
                if (aweme2 != null && (num2 = aweme2.duration) != null) {
                    iIntValue = num2.intValue();
                } else {
                    iIntValue = 0;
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
                C1679480thH.LJIILIIL(false, string3, 1, 0, "share_pannel", str, string4, strValueOf, string, strLIZJ, videoId, null);
                if (((context instanceof Activity) && (topActivity = (Activity) context) != null) || (topActivity = ActivityStack.getTopActivity()) != null) {
                    ToastOpt.LIZIZ(R.string.__res_0x7f111c0c, topActivity);
                }
                String string5 = sharePackage.getExtras().getString(extraKey.getValue(), "");
                Intrinsics.checkNotNullExpressionValue(string5, "getString(...)");
                Aweme aweme6 = this.a;
                if (aweme6 == null || !aweme6.isLive()) {
                    str2 = UGCMonitor.TYPE_VIDEO;
                }
                String string6 = sharePackage.getExtras().getString("previous_page", "");
                Aweme aweme7 = this.a;
                if (aweme7 != null && (num = aweme7.duration) != null) {
                    iIntValue2 = num.intValue();
                }
                String strValueOf2 = String.valueOf(iIntValue2);
                Aweme aweme8 = this.a;
                if (aweme8 != null) {
                    string2 = Integer.valueOf(aweme8.getAwemeType()).toString();
                } else {
                    string2 = null;
                }
                Aweme aweme9 = this.a;
                if (aweme9 != null) {
                    aid = aweme9.getAid();
                } else {
                    aid = null;
                }
                Aweme aweme10 = this.a;
                if (aweme10 != null) {
                    requestId = aweme10.getRequestId();
                } else {
                    requestId = null;
                }
                C1679480thH.LJIJJ(string5, "trans_pannel", str2, string6, strValueOf2, string2, aid, ProfileManager.VERSION, "0", requestId, "登录电脑抖音继续观看", false);
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.shareplatform.root.ShareChannelModel
    public final C1HEQ LJIJJ() {
        return new C1HEQ("default", R.drawable.__res_0x7f082de6, R.color.__res_0x7f06028a, R.color.__res_0x7f060289);
    }

    @Override // com.ss.android.ugc.aweme.shareplatform.root.ShareChannelModel
    public final C1085200eEl LJIJJLI() {
        String string = AppContextManager.INSTANCE.getApplicationContext().getString(R.string.__res_0x7f111c0b);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return new C1085200eEl(string);
    }

    @Override // X.AbstractC1069140dor
    public final boolean LJI() {
        String string;
        C1082940eB7 c1082940eB7;
        Bundle extras;
        SharePackage sharePackageLJJ = LJJ();
        Aweme awemeLJIIIIZZ = null;
        if (sharePackageLJJ != null && (extras = sharePackageLJJ.getExtras()) != null) {
            string = extras.getString(ExtraKey.enterFrom.getValue(), "");
        } else {
            string = null;
        }
        AbstractC1082920eB5 abstractC1082920eB5 = this.p;
        if ((abstractC1082920eB5 instanceof C1082940eB7) && (c1082940eB7 = (C1082940eB7) abstractC1082920eB5) != null) {
            awemeLJIIIIZZ = c1082940eB7.LJIIIIZZ();
        }
        return PCResumeSharePanelEntranceExp.LIZ(awemeLJIIIIZZ, string);
    }
}
