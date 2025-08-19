package com.ss.android.ugc.aweme.shortvideo.ui.common.settingsmanager.items;

import X.C0TA2;
import X.C0TA9;
import X.C0TB8;
import X.C0TDI;
import X.C0TEY;
import X.C0TEZ;
import X.C0TF7;
import X.C718210Rzc;
import X.C745310T5i;
import X.C746990TBu;
import X.C747580TEb;
import androidx.fragment.app.FragmentManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.publish.settings.PublishSettingName;
import com.ss.android.ugc.aweme.publish.settingsmanager.apimanager.PageApi;
import com.ss.android.ugc.aweme.publish.settingsmanager.bean.DisplayPosition;
import com.ss.android.ugc.aweme.publish.settingsmanager.bean.SettingGroup;
import com.ss.android.ugc.aweme.publish.settingsmanager.monitor.SettingUseDataMonitor;
import com.ss.android.ugc.aweme.shortvideo.BaseShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.aweme.shortvideo.ui.DanmakuPermissionDialog;
import com.ss.android.ugc.aweme.shortvideo.ui.common.settingsmanager.items.base.BasePublishButtonSettingItem;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.jvm.internal.AFLambdaS375S0000000_18;
import kotlin.jvm.internal.ALambdaS143S1100000_18;
import kotlin.jvm.internal.ALambdaS245S1100000_18;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes11.dex */
public final class DanmukuSettingItem extends BasePublishButtonSettingItem<Object> implements C0TA2 {
    public final boolean LJIILJJIL;
    public final C0TA9 LJIILL;
    public final DanmukuSettingItem LJIILLIIL;
    public final C745310T5i LJIIZILJ;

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
        C746990TBu c746990TBu = new C746990TBu(R.drawable.__res_0x7f082a3f);
        C0TEZ c0tez = new C0TEZ(new C747580TEb("谁可以发弹幕"), null, 6);
        C0TEZ c0tezLJJIJIIJI = LJJIJIIJI();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("谁可以发弹幕");
        sb.append(LJJIJIIJIL());
        return new C0TEY(c746990TBu, c0tez, c0tezLJJIJIIJI, new C747580TEb(StringBuilderCache.release(sb)));
    }

    public final String LJJIJIIJIL() {
        Integer itemDanmaku = this.LIZ.getEditPermissionModel().getItemDanmaku();
        if (itemDanmaku == null || itemDanmaku.intValue() == 0) {
            return "所有人";
        }
        if (itemDanmaku.intValue() == 1) {
            return "仅粉丝";
        }
        if (itemDanmaku.intValue() == 2) {
            return "仅互关朋友";
        }
        if (itemDanmaku.intValue() != 3) {
            return "所有人";
        }
        return "仅自己";
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v6, types: [X.0T5i] */
    public DanmukuSettingItem(C0TDI params) {
        boolean z;
        super(params);
        Intrinsics.checkNotNullParameter(params, "params");
        if (this.LIZIZ.getPageType() != PageApi.PageType.PUBLISH_PAGE) {
            z = true;
        } else {
            z = false;
        }
        this.LJIILJJIL = z;
        this.LJIILL = new C0TA9(PublishSettingName.DANMUKU, new C0TB8() { // from class: X.0TBE
            {
                SettingGroup settingGroup = SettingGroup.AREA_2;
            }
        });
        this.LJIILLIIL = this;
        this.LJIIZILJ = new SettingUseDataMonitor() { // from class: X.0T5i
            @Override // com.ss.android.ugc.aweme.publish.settingsmanager.monitor.SettingUseDataMonitor
            public final boolean LIZIZ() {
                Integer itemDanmaku = this.LIZLLL.LIZ.getEditPermissionModel().getItemDanmaku();
                if (itemDanmaku != null && itemDanmaku.intValue() == 3) {
                    return false;
                }
                return true;
            }

            @Override // com.ss.android.ugc.aweme.publish.settingsmanager.monitor.SettingUseDataMonitor
            public final Pair<Boolean, String> LIZ() {
                boolean z2;
                String string;
                Integer itemDanmaku = this.LIZLLL.LIZ.getEditPermissionModel().getItemDanmaku();
                if (itemDanmaku != null && itemDanmaku.intValue() == 3) {
                    z2 = false;
                } else {
                    z2 = true;
                }
                Boolean boolValueOf = Boolean.valueOf(z2);
                Integer itemDanmaku2 = this.LIZLLL.LIZ.getEditPermissionModel().getItemDanmaku();
                if (itemDanmaku2 != null) {
                    string = itemDanmaku2.toString();
                } else {
                    string = null;
                }
                return TuplesKt.to(boolValueOf, string);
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
        CreativeMonitorExperiment.LJII("click_danmaku_privacy", new ALambdaS143S1100000_18(this, str, 30));
        C0TF7 c0tf7 = DanmakuPermissionDialog.Companion;
        FragmentManager supportFragmentManager = this.LIZIZ.getActivity().getSupportFragmentManager();
        Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "getSupportFragmentManager(...)");
        BaseShortVideoContext baseShortVideoContextLIZ = C718210Rzc.LIZ(this.LIZ);
        ALambdaS245S1100000_18 aLambdaS245S1100000_18 = new ALambdaS245S1100000_18(this, str, 1);
        AFLambdaS375S0000000_18 aFLambdaS375S0000000_18 = AFLambdaS375S0000000_18.get$arr$(145);
        AFLambdaS375S0000000_18 aFLambdaS375S0000000_182 = AFLambdaS375S0000000_18.get$arr$(146);
        c0tf7.getClass();
        C0TF7.LIZ(supportFragmentManager, baseShortVideoContextLIZ, "谁可以在该视频发弹幕", aLambdaS245S1100000_18, -1, str, aFLambdaS375S0000000_18, aFLambdaS375S0000000_182);
    }
}
