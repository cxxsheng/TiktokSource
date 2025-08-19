package com.ss.android.ugc.aweme.im.business.chat.feature.fullscreenemoji.magicText;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function0;

@SettingsKey("im_magic_text_filter_word")
/* loaded from: classes.dex */
public final class MagicTextConfigSetting {

    @Group
    public static final ArrayList<String> LIZ = CollectionsKt__CollectionsKt.arrayListOf("哦", "呀", "哈", "啦", "哟", "喽", "阿", "啊", "呢", "了", "嘛", "哒", "唉", "吧");
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy((MagicTextConfigSetting$config$2) new Function0<List<? extends String>>() { // from class: com.ss.android.ugc.aweme.im.business.chat.feature.fullscreenemoji.magicText.MagicTextConfigSetting$config$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ List<? extends String> invoke() {
            List<? extends String> list;
            try {
                list = (List) SettingsManager.getInstance().getValueSafely("im_magic_text_filter_word", ArrayList.class, MagicTextConfigSetting.LIZ);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.bu.cha.fea.fullscreenemoji.magicText.MagicTextConfigSetting$config$2", "inv1", "java/lang/Exception", ProfileManager.VERSION);
                list = MagicTextConfigSetting.LIZ;
            }
            if (list == null) {
                return MagicTextConfigSetting.LIZ;
            }
            return list;
        }
    });
}
