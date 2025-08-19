package com.ss.android.ugc.aweme.im.share.group;

import X.C0M60;
import X.C1740710vI2;
import X.C1745020vOz;
import X.C1750440vXj;
import X.C1750450vXk;
import X.C1848800y6N;
import X.C1856210yIK;
import android.content.Context;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import com.bd.im.model.group.dispatch.GroupLinkInfo;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.sdk.providedservices.IMInternalService;
import com.ss.android.ugc.aweme.im.sdk.utils.Options;
import com.ss.android.ugc.aweme.im.service.service.IImGroupService;
import com.ss.android.ugc.aweme.share.ShareProxyService;
import com.ss.android.ugc.aweme.share.socialpanel.dialog.DialogType;
import com.ss.android.ugc.aweme.share.socialpanel.dialog.LinkShareToThirdDialogFragment;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import com.ss.android.ugc.aweme.sharer.ui.SheetAction;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes31.dex */
public final class GroupLinkAction implements SheetAction {
    public final String a;
    public final String b;
    public final String c;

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
        return R.drawable.im_icon_group_link;
    }

    @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
    public final String key() {
        return "group_link";
    }

    @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
    public final int labelId() {
        return R.string.__res_0x7f113da4;
    }

    @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
    public final String labelText() {
        return "";
    }

    @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
    public final int thinIconId() {
        return R.drawable.im_icon_group_link;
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

    public GroupLinkAction(String conversationId, String str) {
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        this.a = conversationId;
        this.b = str;
        this.c = "group_invite_panel";
    }

    @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
    public final void execute(final Context context, final SharePackage sharePackage) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
        if (context instanceof FragmentActivity) {
            IImGroupService groupService = IMInternalService.createIIMInternalServicebyMonsterPlugin(false).getGroupService();
            C1750450vXk c1750450vXk = new C1750450vXk();
            String conversationId = this.a;
            Intrinsics.checkNotNullParameter(conversationId, "conversationId");
            c1750450vXk.LIZ.LIZ = conversationId;
            final int i = 42;
            Function1<GroupLinkInfo, Unit> function1 = new Function1<GroupLinkInfo, Unit>() { // from class: com.ss.android.ugc.aweme.im.share.group.GroupLinkAction.execute.2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(GroupLinkInfo groupLinkInfo) {
                    String shareLinkDesc;
                    GroupLinkInfo groupLinkInfo2 = groupLinkInfo;
                    if (groupLinkInfo2 != null) {
                        shareLinkDesc = groupLinkInfo2.getShareLinkDesc();
                    } else {
                        shareLinkDesc = null;
                    }
                    if (shareLinkDesc != null && shareLinkDesc.length() != 0) {
                        ShareProxyService.extService().markLocalCommand(AppContextManager.INSTANCE.getApplicationContext(), shareLinkDesc);
                        Options.copyToClipboard(context, shareLinkDesc, "GroupLinkAction");
                        C1856210yIK c1856210yIK = LinkShareToThirdDialogFragment.Companion;
                        String str = this.b;
                        String str2 = "";
                        if (str == null) {
                            str = "";
                        }
                        String identifier = sharePackage.getIdentifier();
                        if (identifier == null) {
                            identifier = this.a;
                        }
                        int i2 = i;
                        int type = DialogType.FORCE_OLD.getType();
                        String string = context.getString(R.string.__res_0x7f114136);
                        Pair[] pairArr = new Pair[2];
                        String str3 = this.c;
                        if (str3 != null) {
                            str2 = str3;
                        }
                        pairArr[0] = TuplesKt.to("enter_method", str2);
                        pairArr[1] = TuplesKt.to("conversation_id", this.a);
                        Map mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(pairArr);
                        c1856210yIK.getClass();
                        LinkShareToThirdDialogFragment linkShareToThirdDialogFragmentLIZ = C1856210yIK.LIZ(shareLinkDesc, str, identifier, i2, false, type, string, mapMutableMapOf);
                        FragmentManager supportFragmentManager = ((FragmentActivity) context).getSupportFragmentManager();
                        Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "getSupportFragmentManager(...)");
                        linkShareToThirdDialogFragmentLIZ.showAllowingStateLoss(supportFragmentManager, "GroupLinkAction");
                    } else {
                        C1745020vOz.LJII(C1740710vI2.LIZJ(), R.string.__res_0x7f112c3b, 0, 8);
                    }
                    return Unit.INSTANCE;
                }
            };
            C1750440vXj c1750440vXj = c1750450vXk.LIZ;
            c1750440vXj.LIZIZ = function1;
            groupService.LIZ(c1750440vXj);
            String str = C1848800y6N.LIZ;
            String str2 = this.a;
            String str3 = this.b;
            if (str3 == null) {
                str3 = "chat_setting";
            }
            C1848800y6N.LJJII(str2, str3, "share_link");
        }
    }
}
