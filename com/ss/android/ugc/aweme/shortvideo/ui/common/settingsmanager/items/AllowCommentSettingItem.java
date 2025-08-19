package com.ss.android.ugc.aweme.shortvideo.ui.common.settingsmanager.items;

import X.C0TA2;
import X.C0TA9;
import X.C0TB8;
import X.C0TDI;
import X.C0TEY;
import X.C0TEZ;
import X.C745250T5c;
import X.C746990TBu;
import X.C747580TEb;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.comment.CommentServiceImpl;
import com.ss.android.ugc.aweme.comment.constants.CommentConstants$PermissionChangeScene;
import com.ss.android.ugc.aweme.comment.model.CommentPermissionParam;
import com.ss.android.ugc.aweme.comment.services.CommentService;
import com.ss.android.ugc.aweme.publish.settings.PublishSettingName;
import com.ss.android.ugc.aweme.publish.settingsmanager.apimanager.PageApi;
import com.ss.android.ugc.aweme.publish.settingsmanager.bean.DisplayPosition;
import com.ss.android.ugc.aweme.publish.settingsmanager.bean.SettingGroup;
import com.ss.android.ugc.aweme.publish.settingsmanager.monitor.SettingUseDataMonitor;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.aweme.shortvideo.ui.common.settingsmanager.items.base.BasePublishButtonSettingItem;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.jvm.internal.ALambdaS64S1000000_13;
import kotlin.jvm.internal.ALambdaS902S0100000_18;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes11.dex */
public final class AllowCommentSettingItem extends BasePublishButtonSettingItem<Object> implements C0TA2 {
    public final boolean LJIILJJIL;
    public final C0TA9 LJIILL;
    public final AllowCommentSettingItem LJIILLIIL;
    public final C745250T5c LJIIZILJ;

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

    public final C0TEZ LJJIJIIJI() {
        String strLJJIJIIJIL = LJJIJIIJIL();
        if (!StringExtKt.isNotNullOrEmpty(strLJJIJIIJIL) || strLJJIJIIJIL == null) {
            return null;
        }
        return new C0TEZ(new C747580TEb(strLJJIJIIJIL), null, 6);
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.ui.common.settingsmanager.items.base.BasePublishButtonSettingItem
    public final C0TEY LJJIIJZLJL() {
        C746990TBu c746990TBu = new C746990TBu(R.drawable.__res_0x7f082a3e);
        C0TEZ c0tez = new C0TEZ(new C747580TEb("谁可以评论"), null, 6);
        C0TEZ c0tezLJJIJIIJI = LJJIJIIJI();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("谁可以评论");
        sb.append(LJJIJIIJIL());
        return new C0TEY(c746990TBu, c0tez, c0tezLJJIJIIJI, new C747580TEb(StringBuilderCache.release(sb)));
    }

    public final String LJJIJIIJIL() {
        int commentPermissionStatus = this.LIZ.getEditPermissionModel().getCommentPermissionStatus();
        if (commentPermissionStatus != 0) {
            if (commentPermissionStatus != 1) {
                if (commentPermissionStatus != 2) {
                    if (commentPermissionStatus != 3) {
                        return "";
                    }
                    return "仅自己";
                }
                return "仅互关朋友";
            }
            return "仅粉丝";
        }
        return "所有人";
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v6, types: [X.0T5c] */
    public AllowCommentSettingItem(C0TDI params) {
        boolean z;
        super(params);
        Intrinsics.checkNotNullParameter(params, "params");
        if (this.LIZIZ.getPageType() != PageApi.PageType.PUBLISH_PAGE) {
            z = true;
        } else {
            z = false;
        }
        this.LJIILJJIL = z;
        this.LJIILL = new C0TA9(PublishSettingName.ALLOW_COMMENT, new C0TB8() { // from class: X.0TBD
            {
                SettingGroup settingGroup = SettingGroup.AREA_2;
            }
        });
        this.LJIILLIIL = this;
        this.LJIIZILJ = new SettingUseDataMonitor() { // from class: X.0T5c
            @Override // com.ss.android.ugc.aweme.publish.settingsmanager.monitor.SettingUseDataMonitor
            public final boolean LIZIZ() {
                if (this.LIZLLL.LIZ.getEditPermissionModel().getCommentPermissionStatus() != 3) {
                    return true;
                }
                return false;
            }

            @Override // com.ss.android.ugc.aweme.publish.settingsmanager.monitor.SettingUseDataMonitor
            public final Pair<Boolean, String> LIZ() {
                boolean z2;
                if (this.LIZLLL.LIZ.getEditPermissionModel().getCommentPermissionStatus() != 3) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                return TuplesKt.to(Boolean.valueOf(z2), String.valueOf(this.LIZLLL.LIZ.getEditPermissionModel().getCommentPermissionStatus()));
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.ui.common.settingsmanager.items.base.BasePublishButtonSettingItem
    public final void LJJIIZI(DisplayPosition position, int i) {
        String str;
        Intrinsics.checkNotNullParameter(position, "position");
        if (this.LJIILJJIL) {
            str = "video_edit_page";
        } else {
            str = "video_post_page";
        }
        CreativeMonitorExperiment.LJII("click_comment_privacy", new ALambdaS64S1000000_13(str, 17));
        CommentService.LIZ.getClass();
        CommentServiceImpl.LLLL().LLF(new CommentPermissionParam(null, this.LIZIZ.getActivity(), new Pair(str, "privacy_setting"), CommentConstants$PermissionChangeScene.PUBLISH, this.LIZ.getEditPermissionModel().getCommentPermissionStatus(), null, new ALambdaS902S0100000_18(this, 334), 32));
    }
}
