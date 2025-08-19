package com.ss.android.ugc.aweme.fund.redpacket.model;

import X.C1748690vUu;
import X.C23435090c;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.fund.redpacket.def.AmountSwitchMode;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.random.Random;
import kotlin.ranges.RangesKt___RangesKt;

/* loaded from: classes17.dex */
public final class RedPacketCoverConfig implements Serializable {

    @SerializedName("amount_list")
    public final List<String> amountList;

    @SerializedName("available_duration")
    public final String availableDuration;

    @SerializedName("action_id")
    public final String configId;

    @SerializedName("cover_list")
    public final List<RedPacketCoverInfo> coverInfoList;

    @SerializedName("default_normal_cover")
    public final String defaultNormalCoverId;

    @SerializedName("default_random_cover")
    public final String defaultRandomCoverId;

    @SerializedName("red_dot_tip_show")
    public final boolean redDotShow;

    @SerializedName("refresh_mode")
    public final int refreshMode;

    @SerializedName("selected_guide_desc")
    public final String selectGuideDesc;

    @SerializedName("switch_type_btn")
    public final SwitchTypeBtn switchTypeBtn;

    @SerializedName("type")
    public final String type;

    public final List<String> getAmountList() {
        return this.amountList;
    }

    public final String getAvailableDuration() {
        return this.availableDuration;
    }

    public final String getConfigId() {
        return this.configId;
    }

    public final String getDefaultNormalCoverId() {
        return this.defaultNormalCoverId;
    }

    public final boolean getRedDotShow() {
        return this.redDotShow;
    }

    public final int getRefreshMode() {
        return this.refreshMode;
    }

    public final String getSelectGuideDesc() {
        return this.selectGuideDesc;
    }

    public final SwitchTypeBtn getSwitchTypeBtn() {
        return this.switchTypeBtn;
    }

    public final String getType() {
        return this.type;
    }

    public final boolean isRandomType() {
        return Intrinsics.areEqual(RedPacketType.RANDOM.getValue(), this.type);
    }

    public RedPacketCoverConfig() {
        this(null, null, null, null, null, true, AmountSwitchMode.SWITCH_AMOUNT.getValue(), null, null);
    }

    public final List<RedPacketCoverInfo> getCoverInfoList() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new RedPacketCoverInfo("", C23435090c.LIZ(R.string.__res_0x7f114cf2), "", "", "", null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, "", false));
        if (!this.coverInfoList.isEmpty()) {
            arrayList.addAll(this.coverInfoList);
        }
        return arrayList;
    }

    public final String getDefaultRandomCoverId() {
        RedPacketCoverInfo redPacketCoverInfo;
        String coverId;
        String str = this.defaultRandomCoverId;
        if (!C1748690vUu.LIZ(str) || str == null) {
            List<RedPacketCoverInfo> coverInfoList = getCoverInfoList();
            ArrayList arrayList = new ArrayList();
            for (Object obj : coverInfoList) {
                if (C1748690vUu.LIZ(((RedPacketCoverInfo) obj).getCoverId())) {
                    arrayList.add(obj);
                }
            }
            if (!(!arrayList.isEmpty()) || (redPacketCoverInfo = (RedPacketCoverInfo) arrayList.get(0)) == null || (coverId = redPacketCoverInfo.getCoverId()) == null) {
                return "";
            }
            return coverId;
        }
        return str;
    }

    public final RedPacketCoverInfo getCoverInfoById(String str) {
        if (getCoverInfoList().isEmpty()) {
            return null;
        }
        List<RedPacketCoverInfo> coverInfoList = getCoverInfoList();
        ArrayList arrayList = new ArrayList();
        for (Object obj : coverInfoList) {
            if (Intrinsics.areEqual(((RedPacketCoverInfo) obj).getCoverId(), str)) {
                arrayList.add(obj);
            }
        }
        if (!(!arrayList.isEmpty())) {
            return null;
        }
        return (RedPacketCoverInfo) arrayList.get(0);
    }

    public final RedPacketCoverInfo getNextCoverInfoById(String str) {
        if (!getCoverInfoList().isEmpty()) {
            int i = 0;
            if (str != null && str.length() != 0) {
                List<RedPacketCoverInfo> coverInfoList = getCoverInfoList();
                ArrayList arrayList = new ArrayList();
                for (Object obj : coverInfoList) {
                    if (C1748690vUu.LIZ(((RedPacketCoverInfo) obj).getCoverId())) {
                        arrayList.add(obj);
                    }
                }
                Iterator it = arrayList.iterator();
                int i2 = 0;
                while (it.hasNext()) {
                    Object next = it.next();
                    int i3 = i2 + 1;
                    if (i2 < 0) {
                        CollectionsKt__CollectionsKt.throwIndexOverflow();
                    }
                    if (Intrinsics.areEqual(((RedPacketCoverInfo) next).getCoverId(), str)) {
                        if (i2 < arrayList.size() - 1) {
                            i = i3;
                        }
                        return (RedPacketCoverInfo) arrayList.get(i);
                    }
                    i2 = i3;
                }
            }
        }
        return null;
    }

    public final String getRandomAmount(String lastAmount) {
        Intrinsics.checkNotNullParameter(lastAmount, "lastAmount");
        List<String> list = this.amountList;
        if (list != null && !list.isEmpty()) {
            List<String> list2 = this.amountList;
            ArrayList arrayList = new ArrayList();
            for (Object obj : list2) {
                if (!Intrinsics.areEqual(obj, lastAmount)) {
                    arrayList.add(obj);
                }
            }
            return (String) arrayList.get(RangesKt___RangesKt.random(CollectionsKt__CollectionsKt.getIndices(arrayList), Random.Default));
        }
        return "0.01";
    }

    public final boolean isContainCoverId(String coverId) {
        Intrinsics.checkNotNullParameter(coverId, "coverId");
        if (coverId.length() > 0 && C1748690vUu.LIZIZ(getCoverInfoList())) {
            List<RedPacketCoverInfo> coverInfoList = getCoverInfoList();
            if (!(coverInfoList instanceof Collection) || !coverInfoList.isEmpty()) {
                Iterator<T> it = coverInfoList.iterator();
                while (it.hasNext()) {
                    if (Intrinsics.areEqual(((RedPacketCoverInfo) it.next()).getCoverId(), coverId)) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public RedPacketCoverConfig(String str, String str2, String str3, String str4, String str5, boolean z, int i, SwitchTypeBtn switchTypeBtn, List<String> list) {
        this.configId = str;
        this.type = str2;
        this.availableDuration = str3;
        this.selectGuideDesc = str4;
        this.defaultNormalCoverId = str5;
        this.redDotShow = z;
        this.refreshMode = i;
        this.switchTypeBtn = switchTypeBtn;
        this.amountList = list;
        this.coverInfoList = new ArrayList();
        this.defaultRandomCoverId = "";
    }
}
