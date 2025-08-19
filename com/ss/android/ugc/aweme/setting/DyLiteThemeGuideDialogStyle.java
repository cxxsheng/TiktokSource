package com.ss.android.ugc.aweme.setting;

import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.AFLambdaS318S0000000_20;
import kotlin.jvm.internal.Intrinsics;

@ABKey("theme_dialog_under_dark_mode_style")
/* loaded from: classes14.dex */
public final class DyLiteThemeGuideDialogStyle {

    @Group(isDefault = true, value = "保留背景设置跳转，左侧'保持现状'，右侧'立即体验'")
    public static final int DEFAULT_DARK_STYLE = 0;
    public static final DyLiteThemeGuideDialogStyle INSTANCE = new DyLiteThemeGuideDialogStyle();

    @Group("隐藏背景设置跳转，左侧'保持现状'，右侧'去体验'")
    public static final int DEFAULT_DARK_STYLE2 = 1;

    @Group("不显示引导弹窗")
    public static final int NO_GUIDE = 2;
    public static final Lazy value$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS318S0000000_20.get$arr$(569));
    public static final String title = "欢迎体验抖音浅色模式";
    public static final String message = "您也可以在背景设置中进行更多操作";
    public static final String noJumpMessage = "点击\"去体验\"前往背景设置页面进行设置";
    public static final String TAG = "ATheme_LiteGuideConfig";

    public static final class DyLiteThemeGuideDialogConfig {
        public final String desc;
        public final BtnAction leftBtnAction;
        public final String leftBtnText;
        public final BtnAction rightBtnAction;
        public final String rightBtnText;
        public final boolean showJumpSettingEntrance;
        public final String title;

        public final DyLiteThemeGuideDialogConfig copy(String title, String desc, boolean z, BtnAction leftBtnAction, BtnAction rightBtnAction, String leftBtnText, String rightBtnText) {
            Intrinsics.checkNotNullParameter(title, "title");
            Intrinsics.checkNotNullParameter(desc, "desc");
            Intrinsics.checkNotNullParameter(leftBtnAction, "leftBtnAction");
            Intrinsics.checkNotNullParameter(rightBtnAction, "rightBtnAction");
            Intrinsics.checkNotNullParameter(leftBtnText, "leftBtnText");
            Intrinsics.checkNotNullParameter(rightBtnText, "rightBtnText");
            return new DyLiteThemeGuideDialogConfig(title, desc, z, leftBtnAction, rightBtnAction, leftBtnText, rightBtnText);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof DyLiteThemeGuideDialogConfig)) {
                return false;
            }
            DyLiteThemeGuideDialogConfig dyLiteThemeGuideDialogConfig = (DyLiteThemeGuideDialogConfig) obj;
            return Intrinsics.areEqual(this.title, dyLiteThemeGuideDialogConfig.title) && Intrinsics.areEqual(this.desc, dyLiteThemeGuideDialogConfig.desc) && this.showJumpSettingEntrance == dyLiteThemeGuideDialogConfig.showJumpSettingEntrance && this.leftBtnAction == dyLiteThemeGuideDialogConfig.leftBtnAction && this.rightBtnAction == dyLiteThemeGuideDialogConfig.rightBtnAction && Intrinsics.areEqual(this.leftBtnText, dyLiteThemeGuideDialogConfig.leftBtnText) && Intrinsics.areEqual(this.rightBtnText, dyLiteThemeGuideDialogConfig.rightBtnText);
        }

        public int hashCode() {
            return (((((((((((this.title.hashCode() * 31) + this.desc.hashCode()) * 31) + (this.showJumpSettingEntrance ? 1231 : 1237)) * 31) + this.leftBtnAction.hashCode()) * 31) + this.rightBtnAction.hashCode()) * 31) + this.leftBtnText.hashCode()) * 31) + this.rightBtnText.hashCode();
        }

        public final String getDesc() {
            return this.desc;
        }

        public final BtnAction getLeftBtnAction() {
            return this.leftBtnAction;
        }

        public final String getLeftBtnText() {
            return this.leftBtnText;
        }

        public final BtnAction getRightBtnAction() {
            return this.rightBtnAction;
        }

        public final String getRightBtnText() {
            return this.rightBtnText;
        }

        public final boolean getShowJumpSettingEntrance() {
            return this.showJumpSettingEntrance;
        }

        public final String getTitle() {
            return this.title;
        }

        public String toString() {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("DyLiteConfig(title='");
            sb.append(this.title);
            sb.append("', desc='");
            sb.append(this.desc);
            sb.append("', showJumpSettingEntrance=");
            sb.append(this.showJumpSettingEntrance);
            sb.append(", leftBtnAction=");
            sb.append(this.leftBtnAction);
            sb.append(", rightBtnAction=");
            sb.append(this.rightBtnAction);
            sb.append(", leftBtnText='");
            sb.append(this.leftBtnText);
            sb.append("', rightBtnText='");
            sb.append(this.rightBtnText);
            sb.append("')");
            return StringBuilderCache.release(sb);
        }

        public DyLiteThemeGuideDialogConfig(String title, String desc, boolean z, BtnAction leftBtnAction, BtnAction rightBtnAction, String leftBtnText, String rightBtnText) {
            Intrinsics.checkNotNullParameter(title, "title");
            Intrinsics.checkNotNullParameter(desc, "desc");
            Intrinsics.checkNotNullParameter(leftBtnAction, "leftBtnAction");
            Intrinsics.checkNotNullParameter(rightBtnAction, "rightBtnAction");
            Intrinsics.checkNotNullParameter(leftBtnText, "leftBtnText");
            Intrinsics.checkNotNullParameter(rightBtnText, "rightBtnText");
            this.title = title;
            this.desc = desc;
            this.showJumpSettingEntrance = z;
            this.leftBtnAction = leftBtnAction;
            this.rightBtnAction = rightBtnAction;
            this.leftBtnText = leftBtnText;
            this.rightBtnText = rightBtnText;
        }
    }

    public final int getDEFAULT_DARK_STYLE() {
        return DEFAULT_DARK_STYLE;
    }

    public final int getDEFAULT_DARK_STYLE2() {
        return DEFAULT_DARK_STYLE2;
    }

    public final int getNO_GUIDE() {
        return NO_GUIDE;
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class BtnAction {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ BtnAction[] $VALUES;
        public static final BtnAction GO_LIGHT = new BtnAction("GO_LIGHT", 0);
        public static final BtnAction GO_DARK = new BtnAction("GO_DARK", 1);
        public static final BtnAction DO_NOTHING = new BtnAction("DO_NOTHING", 2);
        public static final BtnAction JUMP_SETTING = new BtnAction("JUMP_SETTING", 3);

        public static final /* synthetic */ BtnAction[] $values() {
            return new BtnAction[]{GO_LIGHT, GO_DARK, DO_NOTHING, JUMP_SETTING};
        }

        public static EnumEntries<BtnAction> getEntries() {
            return $ENTRIES;
        }

        public static BtnAction[] values() {
            return (BtnAction[]) $VALUES.clone();
        }

        static {
            BtnAction[] btnActionArr$values = $values();
            $VALUES = btnActionArr$values;
            $ENTRIES = EnumEntriesKt.enumEntries(btnActionArr$values);
        }

        public static BtnAction valueOf(String str) {
            return (BtnAction) Enum.valueOf(BtnAction.class, str);
        }

        public BtnAction(String str, int i) {
        }
    }

    private final int getValue() {
        return ((Number) value$delegate.getValue()).intValue();
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x0095  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final com.ss.android.ugc.aweme.setting.DyLiteThemeGuideDialogStyle.DyLiteThemeGuideDialogConfig getConfig() {
        /*
            r11 = this;
            boolean r5 = com.ss.android.ugc.aweme.setting.TiktokSkinHelper.isNightMode()
            com.ss.android.ugc.aweme.setting.ThemeSwitchShow r4 = com.ss.android.ugc.aweme.setting.ThemeSwitchShow.INSTANCE
            java.lang.Integer r3 = r4.getExperimentValue()
            int r1 = r4.getLIGHT_DEFAULT()
            r2 = 0
            if (r3 == 0) goto L34
            int r0 = r3.intValue()
            if (r0 != r1) goto L34
            if (r5 != 0) goto L95
            com.ss.android.ugc.aweme.setting.DyLiteThemeGuideDialogStyle$DyLiteThemeGuideDialogConfig r3 = new com.ss.android.ugc.aweme.setting.DyLiteThemeGuideDialogStyle$DyLiteThemeGuideDialogConfig
            java.lang.String r4 = com.ss.android.ugc.aweme.setting.DyLiteThemeGuideDialogStyle.title
            java.lang.String r5 = com.ss.android.ugc.aweme.setting.DyLiteThemeGuideDialogStyle.message
            r6 = 1
            com.ss.android.ugc.aweme.setting.DyLiteThemeGuideDialogStyle$BtnAction r7 = com.ss.android.ugc.aweme.setting.DyLiteThemeGuideDialogStyle.BtnAction.GO_DARK
            com.ss.android.ugc.aweme.setting.DyLiteThemeGuideDialogStyle$BtnAction r8 = com.ss.android.ugc.aweme.setting.DyLiteThemeGuideDialogStyle.BtnAction.DO_NOTHING
            java.lang.String r9 = "使用经典模式"
            java.lang.String r10 = "好的"
            r3.<init>(r4, r5, r6, r7, r8, r9, r10)
        L2b:
            int r1 = r11.getValue()
            int r0 = com.ss.android.ugc.aweme.setting.DyLiteThemeGuideDialogStyle.NO_GUIDE
            if (r1 == r0) goto L97
            return r3
        L34:
            int r1 = r4.getFOLLOW_TWILIGHT()
            if (r3 == 0) goto L59
            int r0 = r3.intValue()
            if (r0 != r1) goto L59
            boolean r0 = com.ss.android.ugc.aweme.setting.TiktokSkinHelper.isNightMode()
            if (r0 != 0) goto L95
            com.ss.android.ugc.aweme.setting.DyLiteThemeGuideDialogStyle$DyLiteThemeGuideDialogConfig r3 = new com.ss.android.ugc.aweme.setting.DyLiteThemeGuideDialogStyle$DyLiteThemeGuideDialogConfig
            java.lang.String r4 = com.ss.android.ugc.aweme.setting.DyLiteThemeGuideDialogStyle.title
            java.lang.String r5 = com.ss.android.ugc.aweme.setting.DyLiteThemeGuideDialogStyle.message
            r6 = 1
            com.ss.android.ugc.aweme.setting.DyLiteThemeGuideDialogStyle$BtnAction r7 = com.ss.android.ugc.aweme.setting.DyLiteThemeGuideDialogStyle.BtnAction.GO_DARK
            com.ss.android.ugc.aweme.setting.DyLiteThemeGuideDialogStyle$BtnAction r8 = com.ss.android.ugc.aweme.setting.DyLiteThemeGuideDialogStyle.BtnAction.DO_NOTHING
            java.lang.String r9 = "使用经典模式"
            java.lang.String r10 = "好的"
            r3.<init>(r4, r5, r6, r7, r8, r9, r10)
            goto L2b
        L59:
            int r1 = r4.getDARK_DEFAULT()
            if (r3 == 0) goto L95
            int r0 = r3.intValue()
            if (r0 != r1) goto L95
            if (r5 == 0) goto L95
            int r1 = r11.getValue()
            int r0 = com.ss.android.ugc.aweme.setting.DyLiteThemeGuideDialogStyle.DEFAULT_DARK_STYLE
            if (r1 != r0) goto L82
            com.ss.android.ugc.aweme.setting.DyLiteThemeGuideDialogStyle$DyLiteThemeGuideDialogConfig r3 = new com.ss.android.ugc.aweme.setting.DyLiteThemeGuideDialogStyle$DyLiteThemeGuideDialogConfig
            java.lang.String r4 = com.ss.android.ugc.aweme.setting.DyLiteThemeGuideDialogStyle.title
            java.lang.String r5 = com.ss.android.ugc.aweme.setting.DyLiteThemeGuideDialogStyle.message
            r6 = 1
            com.ss.android.ugc.aweme.setting.DyLiteThemeGuideDialogStyle$BtnAction r7 = com.ss.android.ugc.aweme.setting.DyLiteThemeGuideDialogStyle.BtnAction.DO_NOTHING
            com.ss.android.ugc.aweme.setting.DyLiteThemeGuideDialogStyle$BtnAction r8 = com.ss.android.ugc.aweme.setting.DyLiteThemeGuideDialogStyle.BtnAction.GO_LIGHT
            java.lang.String r9 = "保持现状"
            java.lang.String r10 = "立即体验"
            r3.<init>(r4, r5, r6, r7, r8, r9, r10)
            goto L2b
        L82:
            com.ss.android.ugc.aweme.setting.DyLiteThemeGuideDialogStyle$DyLiteThemeGuideDialogConfig r3 = new com.ss.android.ugc.aweme.setting.DyLiteThemeGuideDialogStyle$DyLiteThemeGuideDialogConfig
            java.lang.String r4 = com.ss.android.ugc.aweme.setting.DyLiteThemeGuideDialogStyle.title
            java.lang.String r5 = com.ss.android.ugc.aweme.setting.DyLiteThemeGuideDialogStyle.noJumpMessage
            r6 = 0
            com.ss.android.ugc.aweme.setting.DyLiteThemeGuideDialogStyle$BtnAction r7 = com.ss.android.ugc.aweme.setting.DyLiteThemeGuideDialogStyle.BtnAction.DO_NOTHING
            com.ss.android.ugc.aweme.setting.DyLiteThemeGuideDialogStyle$BtnAction r8 = com.ss.android.ugc.aweme.setting.DyLiteThemeGuideDialogStyle.BtnAction.JUMP_SETTING
            java.lang.String r9 = "保持现状"
            java.lang.String r10 = "去体验"
            r3.<init>(r4, r5, r6, r7, r8, r9, r10)
            goto L2b
        L95:
            r3 = r2
            goto L2b
        L97:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.setting.DyLiteThemeGuideDialogStyle.getConfig():com.ss.android.ugc.aweme.setting.DyLiteThemeGuideDialogStyle$DyLiteThemeGuideDialogConfig");
    }
}
