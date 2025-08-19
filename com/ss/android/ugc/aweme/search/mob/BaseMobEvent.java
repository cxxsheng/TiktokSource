package com.ss.android.ugc.aweme.search.mob;

import X.AbstractC20793016Ib;
import X.C888350YmM;
import X.C888760Yn1;
import android.view.View;
import androidx.fragment.app.Fragment;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.android.btm.api.model.PageFinder;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.ss.android.ugc.aweme.search.ISearchService;
import com.ss.android.ugc.aweme.search.channelmob.ChannelLogData;
import com.ss.android.ugc.aweme.search.components.tool.ChannelLogDataWrapper;
import com.ss.android.ugc.aweme.search.mob.BaseMobEvent;
import com.ss.android.ugc.aweme.utils.FormatExtensionKtKt;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import com.ss.ugc.aweme.DcmInfo;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;
import kotlin.Deprecated;
import kotlin.ReplaceWith;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes15.dex */
public class BaseMobEvent<T extends BaseMobEvent<T>> extends AbstractC20793016Ib<T> {
    public static final /* synthetic */ int LJJI = 0;
    public final HashMap<String, String> LJIJJ;
    public ChannelLogDataWrapper LJIJJLI;
    public DcmInfo LJIL;
    public Boolean LJJ;

    @Override // X.AbstractC20793016Ib
    public void LJIIJJI() {
    }

    public void LJIJJLI() {
    }

    @Override // X.AbstractC20793016Ib
    public final void LJIILJJIL() {
    }

    @Override // X.AbstractC20793016Ib
    public final void LJIJ() {
        super.LJIJ();
        ((HashMap) this.LJIILIIL).putAll(this.LJIJJ);
        ChannelLogDataWrapper channelLogDataWrapper = this.LJIJJLI;
        if (channelLogDataWrapper != null) {
            C888760Yn1 c888760Yn1 = ChannelLogData.Companion;
            Map<String, String> map = this.LJIILIIL;
            ChannelLogData channelLogData = channelLogDataWrapper.getChannelLogData();
            Set<String> coverWhiteList = channelLogDataWrapper.getCoverWhiteList();
            c888760Yn1.getClass();
            Map mapLIZIZ = C888760Yn1.LIZIZ(map, channelLogData, coverWhiteList, true);
            ((HashMap) this.LJIILIIL).clear();
            ((HashMap) this.LJIILIIL).putAll(mapLIZIZ);
        }
        if (this.LJIL != null) {
            ISearchService.Companion.LIZ(ISearchService.LIZ).LLZZJLIL().LIZIZ(this, this.LJIL, this.LJJ);
        }
        if (((HashMap) this.LJIILIIL).containsKey("entity_paths")) {
            ((HashMap) this.LJIILIIL).remove("entity_paths");
        }
        this.LJIL = null;
        this.LJJ = null;
    }

    @Deprecated(message = "use setChannelLogData instead", replaceWith = @ReplaceWith(expression = "setChannelLogData", imports = {}))
    public final void LJJJJ(ChannelLogDataWrapper channelLogDataWrapper) {
        this.LJIJJLI = channelLogDataWrapper;
        Intrinsics.checkNotNull(this, "null cannot be cast to non-null type T of com.ss.android.ugc.aweme.search.mob.BaseMobEvent");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BaseMobEvent(String eventName) {
        super(eventName);
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        this.LJIJJ = new HashMap<>();
    }

    public final void LJJIFFI(String str) {
        LJJI("author_id", str);
        Intrinsics.checkNotNull(this, "null cannot be cast to non-null type T of com.ss.android.ugc.aweme.search.mob.BaseMobEvent");
    }

    @Deprecated(message = "使用该方法获取不到btm_pre", replaceWith = @ReplaceWith(expression = "com.ss.android.ugc.aweme.search.mob.BaseMobEvent.btmMap", imports = {}))
    public final void LJJIIJ(String str) {
        LJJI("btm", str);
        Intrinsics.checkNotNull(this, "null cannot be cast to non-null type T of com.ss.android.ugc.aweme.search.mob.BaseMobEvent");
    }

    @Deprecated(message = "btm_id难以理解", replaceWith = @ReplaceWith(expression = "com.ss.android.ugc.aweme.search.mob.BaseMobEvent.btmMap", imports = {}))
    public final void LJJIIJZLJL(String str) {
        LJJI("btm_id", str);
        Intrinsics.checkNotNull(this, "null cannot be cast to non-null type T of com.ss.android.ugc.aweme.search.mob.BaseMobEvent");
    }

    public final void LJJIIZI(String str) {
        LJJI("column_type", str);
        Intrinsics.checkNotNull(this, "null cannot be cast to non-null type T of com.ss.android.ugc.aweme.search.mob.BaseMobEvent");
    }

    public final void LJJIJIIJI(String str) {
        this.LIZJ = str;
        LJIJJLI();
        LJJI("enter_from", str);
        Intrinsics.checkNotNull(this, "null cannot be cast to non-null type T of com.ss.android.ugc.aweme.search.mob.BaseMobEvent");
    }

    public final void LJJIJIIJIL(String str) {
        if (str != null) {
            this.LJIJJ.put("enter_group_id", str);
        }
        Intrinsics.checkNotNull(this, "null cannot be cast to non-null type T of com.ss.android.ugc.aweme.search.mob.BaseMobEvent");
    }

    public final void LJJIJIL(String str) {
        LJJI("group_id", str);
        Intrinsics.checkNotNull(this, "null cannot be cast to non-null type T of com.ss.android.ugc.aweme.search.mob.BaseMobEvent");
    }

    public final void LJJIL(String str) {
        LJJI("music_id", str);
        Intrinsics.checkNotNull(this, "null cannot be cast to non-null type T of com.ss.android.ugc.aweme.search.mob.BaseMobEvent");
    }

    public final void LJJIZ(Integer num) {
        LJJI("photo_num", String.valueOf(num));
        Intrinsics.checkNotNull(this, "null cannot be cast to non-null type T of com.ss.android.ugc.aweme.search.mob.BaseMobEvent");
    }

    public final void LJJJ(String str) {
        LJJI("previous_page", str);
        Intrinsics.checkNotNull(this, "null cannot be cast to non-null type T of com.ss.android.ugc.aweme.search.mob.BaseMobEvent");
    }

    public final void LJJJI(String str) {
        LJJI("request_id", str);
        Intrinsics.checkNotNull(this, "null cannot be cast to non-null type T of com.ss.android.ugc.aweme.search.mob.BaseMobEvent");
    }

    public final void LJJJIL(ChannelLogData channelLogData) {
        Map<String, String> map = this.LJIILIIL;
        Intrinsics.checkNotNullExpressionValue(map, "getParams(...)");
        C888350YmM.LIZ(map, channelLogData);
        Intrinsics.checkNotNull(this, "null cannot be cast to non-null type T of com.ss.android.ugc.aweme.search.mob.BaseMobEvent");
    }

    public final void LJJIJLIJ(String str) {
        boolean z;
        if (str.length() == 0) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            Intrinsics.checkNotNull(this, "null cannot be cast to non-null type T of com.ss.android.ugc.aweme.search.mob.BaseMobEvent");
        } else {
            LJJI("link_user_id", str);
            Intrinsics.checkNotNull(this, "null cannot be cast to non-null type T of com.ss.android.ugc.aweme.search.mob.BaseMobEvent");
        }
    }

    public final void LJJIIZ(Map map) {
        String string;
        if (map != null) {
            for (Map.Entry entry : map.entrySet()) {
                Object value = entry.getValue();
                if (value != null && (string = value.toString()) != null) {
                    LJJI((String) entry.getKey(), string);
                }
            }
        }
        Intrinsics.checkNotNull(this, "null cannot be cast to non-null type T of com.ss.android.ugc.aweme.search.mob.BaseMobEvent");
    }

    public final void LJJIJL(String str) {
        boolean z;
        if (str.length() == 0) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            Intrinsics.checkNotNull(this, "null cannot be cast to non-null type T of com.ss.android.ugc.aweme.search.mob.BaseMobEvent");
            return;
        }
        LJJI("joint_anchor_id", str);
        LJJI("is_joint_room", ProfileManager.VERSION);
        Intrinsics.checkNotNull(this, "null cannot be cast to non-null type T of com.ss.android.ugc.aweme.search.mob.BaseMobEvent");
    }

    public final void LJJIJ(DcmInfo dcmInfo, boolean z) {
        this.LJIL = dcmInfo;
        this.LJJ = Boolean.valueOf(z);
        Intrinsics.checkNotNull(this, "null cannot be cast to non-null type T of com.ss.android.ugc.aweme.search.mob.BaseMobEvent");
    }

    public final void LJJI(String key, String str) {
        Intrinsics.checkNotNullParameter(key, "key");
        if (str != null && str.length() != 0) {
            this.LJIJJ.put(key, str);
        }
        Intrinsics.checkNotNull(this, "null cannot be cast to non-null type T of com.ss.android.ugc.aweme.search.mob.BaseMobEvent");
    }

    public final void LJJII(View view, String param) {
        Intrinsics.checkNotNullParameter(param, "param");
        BtmSDK btmSDK = BtmSDK.INSTANCE;
        PageFinder pageFinderVia = PageFinder.via(view);
        Intrinsics.checkNotNullExpressionValue(pageFinderVia, "via(...)");
        LJJIIZ(btmSDK.createReportParams(param, pageFinderVia));
        Intrinsics.checkNotNull(this, "null cannot be cast to non-null type T of com.ss.android.ugc.aweme.search.mob.BaseMobEvent");
    }

    public final void LJJIII(Fragment fragment, String param) {
        Intrinsics.checkNotNullParameter(param, "param");
        BtmSDK btmSDK = BtmSDK.INSTANCE;
        PageFinder pageFinderVia = PageFinder.via(fragment);
        Intrinsics.checkNotNullExpressionValue(pageFinderVia, "via(...)");
        LJJIIZ(btmSDK.createReportParams(param, pageFinderVia));
        Intrinsics.checkNotNull(this, "null cannot be cast to non-null type T of com.ss.android.ugc.aweme.search.mob.BaseMobEvent");
    }

    public final void LJIL(Map map, boolean z) {
        if (map == null) {
            Intrinsics.checkNotNull(this, "null cannot be cast to non-null type T of com.ss.android.ugc.aweme.search.mob.BaseMobEvent");
            return;
        }
        for (Map.Entry entry : map.entrySet()) {
            if (z || !this.LJIJJ.containsKey(entry.getKey())) {
                Object value = entry.getValue();
                if (entry.getKey() instanceof String) {
                    if (value instanceof String) {
                        LJJI(String.valueOf(entry.getKey()), (String) value);
                    } else {
                        LJJI(String.valueOf(entry.getKey()), GsonProtectorUtils.toJson(GsonUtil.getGson(), value));
                    }
                }
            }
        }
        Intrinsics.checkNotNull(this, "null cannot be cast to non-null type T of com.ss.android.ugc.aweme.search.mob.BaseMobEvent");
    }

    public final void LJJ(Map map, boolean z) {
        if (map == null) {
            Intrinsics.checkNotNull(this, "null cannot be cast to non-null type T of com.ss.android.ugc.aweme.search.mob.BaseMobEvent");
            return;
        }
        for (Map.Entry entry : map.entrySet()) {
            if (z || !this.LJIJJ.containsKey(entry.getKey())) {
                Object value = entry.getValue();
                if (value instanceof String) {
                    LJJI((String) entry.getKey(), (String) value);
                } else {
                    LJJI((String) entry.getKey(), FormatExtensionKtKt.toJSONString(value));
                }
            }
        }
        Intrinsics.checkNotNull(this, "null cannot be cast to non-null type T of com.ss.android.ugc.aweme.search.mob.BaseMobEvent");
    }
}
