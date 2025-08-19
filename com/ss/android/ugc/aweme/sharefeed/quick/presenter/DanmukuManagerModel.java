package com.ss.android.ugc.aweme.sharefeed.quick.presenter;

import X.AbstractC1082920eB5;
import X.C0CZB;
import X.C1081400e8d;
import X.C1085200eEl;
import X.C1HEQ;
import X.InterfaceC1081140e8D;
import android.app.Activity;
import android.content.Context;
import android.widget.ImageView;
import android.widget.TextView;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.toast.DuxToastCenterLocation;
import com.bytedance.dux.toast.DuxToastContent;
import com.bytedance.dux.toast.DuxToastV2;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.danmaku.DanmakuService;
import com.ss.android.ugc.aweme.feed.danmaku.IDanmakuService;
import com.ss.android.ugc.aweme.feed.model.VideoControl;
import com.ss.android.ugc.aweme.sharePlatformApi.ChannelKey;
import com.ss.android.ugc.aweme.shareplatform.root.ChannelUiKey;
import com.ss.android.ugc.aweme.shareplatform.root.ShareChannelModel;
import com.ss.android.ugc.aweme.sharer.panelmodel.base.ChannelItem;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import com.ss.android.ugc.aweme.sharer.ui.SheetAction;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.ss.ugc.aweme.CoCreatorStruct;
import com.ss.ugc.aweme.CooperationInfoStruct;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public final class DanmukuManagerModel extends ShareChannelModel {
    public int u;
    public final ChannelKey v;
    public final int w;

    @Override // com.ss.android.ugc.aweme.shareplatform.root.ShareChannelModel, X.AbstractC1069140dor
    public final int LJIIIIZZ() {
        return this.u;
    }

    @Override // X.AbstractC1069140dor
    public final InterfaceC1081140e8D LJIIJ() {
        return this.v;
    }

    @Override // X.AbstractC1069140dor
    public final Class<? extends ChannelItem> LJIILIIL() {
        return DanmukuMangerItem.class;
    }

    @Override // com.ss.android.ugc.aweme.shareplatform.root.ShareChannelModel
    public final int LJIIZILJ() {
        return this.w;
    }

    @Override // com.ss.android.ugc.aweme.shareplatform.root.ShareChannelModel
    public final SheetAction LJIILL() {
        return new SheetAction() { // from class: X.0eDR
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
                return R.drawable.__res_0x7f082bd4;
            }

            @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
            public final int labelId() {
                return R.string.__res_0x7f114f7e;
            }

            @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
            public final String labelText() {
                return "";
            }

            @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
            public final int thinIconId() {
                return R.drawable.__res_0x7f082bd4;
            }

            @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
            public final String key() {
                return ChannelKey.danmukuManager.getValue();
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

            @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
            public final void execute(Context context, SharePackage sharePackage) {
                boolean z;
                String str;
                boolean z2;
                IDanmakuService iDanmakuServiceLIZ;
                List<CoCreatorStruct> list;
                CooperationInfoStruct cooperationInfoStruct;
                List<CoCreatorStruct> list2;
                Intrinsics.checkNotNullParameter(context, "context");
                Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
                Integer numValueOf = null;
                if (!Intrinsics.areEqual(C1081400e8d.LIZ(this.a).getAuthorUid(), AccountProxyService.get().userService().getCurUserId()) || ((cooperationInfoStruct = C1081400e8d.LIZIZ(this.a).cooperationInfo) != null && (list2 = cooperationInfoStruct.coCreators) != null && !list2.isEmpty() && !Intrinsics.areEqual(C1081400e8d.LIZIZ(this.a).getAuthorUid(), AccountProxyService.get().userService().getCurUserId()))) {
                    z = true;
                } else {
                    z = false;
                }
                Pair[] pairArr = new Pair[6];
                pairArr[0] = TuplesKt.to("button_type", "danmaku");
                if (z) {
                    str = ProfileManager.VERSION;
                } else {
                    str = "0";
                }
                pairArr[1] = TuplesKt.to("is_grey", str);
                pairArr[2] = TuplesKt.to("item_id", String.valueOf(C1081400e8d.LIZ(this.a).getAid()));
                pairArr[3] = TuplesKt.to("publish_time", String.valueOf(C1081400e8d.LIZ(this.a).getCreateTime()));
                Integer num = C1081400e8d.LIZ(this.a).duration;
                if (num != null) {
                    numValueOf = Integer.valueOf(num.intValue() / 1000);
                }
                pairArr[4] = TuplesKt.to("video_duration", String.valueOf(numValueOf));
                pairArr[5] = TuplesKt.to("author_id", C1081400e8d.LIZ(this.a).getAuthorUid());
                TrackerAttributionWrapper.mobClickHelperOnEventV3("content_management_more_popup_button_click", MapsKt__MapsKt.hashMapOf(pairArr), "com.ss.android.ugc.aweme.sharefeed.quick.presenter.DanmukuManagerModel", "com.ss.android.ugc.aweme.sharefeed.quick.presenter.DanmukuManagerModel$getAction$1", "execute", "(Landroid/content/Context;Lcom/ss/android/ugc/aweme/sharer/ui/SharePackage;)V", "0");
                CooperationInfoStruct cooperationInfoStruct2 = C1081400e8d.LIZIZ(this.a).cooperationInfo;
                if (cooperationInfoStruct2 != null && (list = cooperationInfoStruct2.coCreators) != null && !list.isEmpty()) {
                    z2 = false;
                } else {
                    z2 = true;
                }
                if (!z2 && !Intrinsics.areEqual(C1081400e8d.LIZIZ(this.a).getAuthorUid(), AccountProxyService.get().userService().getCurUserId())) {
                    DuxToastV2 duxToastV2 = DuxToastV2.INSTANCE;
                    Activity topActivity = ActivityStack.getTopActivity();
                    Intrinsics.checkNotNullExpressionValue(topActivity, "getTopActivity(...)");
                    duxToastV2.LJFF(topActivity, new DuxToastContent.DuxToastTextContent("被邀请共创的作品暂不支持管理评论"), null, new DuxToastCenterLocation(0, 0), 3000, true, false, false);
                    return;
                }
                if (Intrinsics.areEqual(C1081400e8d.LIZ(this.a).getAuthorUid(), AccountProxyService.get().userService().getCurUserId()) && (iDanmakuServiceLIZ = DanmakuService.LIZ()) != null && iDanmakuServiceLIZ.v0(C1081400e8d.LIZ(this.a))) {
                    IDanmakuService iDanmakuServiceLIZ2 = DanmakuService.LIZ();
                    if (iDanmakuServiceLIZ2 != null) {
                        iDanmakuServiceLIZ2.Y(context, C1081400e8d.LIZ(this.a));
                        return;
                    }
                    return;
                }
                DuxToastV2 duxToastV22 = DuxToastV2.INSTANCE;
                Activity topActivity2 = ActivityStack.getTopActivity();
                Intrinsics.checkNotNullExpressionValue(topActivity2, "getTopActivity(...)");
                duxToastV22.LJFF(topActivity2, new DuxToastContent.DuxToastTextContent("本作品暂不支持管理弹幕"), null, new DuxToastCenterLocation(0, 0), 3000, true, false, false);
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.shareplatform.root.ShareChannelModel
    public final C1085200eEl LJIJJLI() {
        return new C1085200eEl(R.string.__res_0x7f114f7e, "default");
    }

    @Override // X.InterfaceC1088310eJm
    public final C1HEQ getIcon() {
        return new C1HEQ(R.drawable.__res_0x7f082bd5, Integer.valueOf(R.color.TextPrimary));
    }

    @Override // X.AbstractC1069140dor
    public final boolean LJI() {
        VideoControl videoControl = C1081400e8d.LIZ(this).getVideoControl();
        boolean z = false;
        if (videoControl != null && videoControl.timerStatus == 0) {
            z = true;
        }
        return !z;
    }

    @Override // com.ss.android.ugc.aweme.shareplatform.root.ShareChannelModel, X.AbstractC1069140dor, X.InterfaceC1064730dhk
    public final void LJ(int i) {
        this.u = i;
    }

    public DanmukuManagerModel(AbstractC1082920eB5 commonModel) {
        Intrinsics.checkNotNullParameter(commonModel, "commonModel");
        this.d = new C0CZB("", new LinkedHashMap(), new LinkedHashMap(), new LinkedHashMap(), "", 0);
        this.p = commonModel;
        this.u = ChannelUiKey.VER_LONG_TYPE.getKey();
        this.v = ChannelKey.commentManager;
        this.w = 3;
    }
}
