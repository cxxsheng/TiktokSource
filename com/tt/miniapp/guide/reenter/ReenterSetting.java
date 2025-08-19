package com.tt.miniapp.guide.reenter;

import com.bytedance.memoryx.StringBuilderCache;
import com.tt.miniapp.guide.ReenterGuideHelper;
import java.util.ArrayList;

/* loaded from: classes30.dex */
public class ReenterSetting {
    public String image = "https://sf16-muse-va.ibytedtos.com/obj/developer-alisg/overseas/libra/assets/2dd46000392b8a5723210.png";
    public String title = "Click ‘Explore’ to find games！";
    public String buttonColor = "#000000";
    public String buttonText = "Got it";
    public int count = ReenterGuideHelper.DEFAULT_COUNT;
    public int nowCnt = -1;
    public ArrayList<String> blackList = new ArrayList<>();
    public int styleCode = 0;

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("{image: ");
        sb.append(this.image);
        sb.append(",count: ");
        sb.append(this.count);
        sb.append(",title: ");
        sb.append(this.title);
        sb.append(",buttonColor: ");
        sb.append(this.buttonColor);
        sb.append(",buttonText: ");
        sb.append(this.buttonText);
        sb.append("blackList: ");
        sb.append(this.blackList.toString());
        sb.append("}");
        return StringBuilderCache.release(sb);
    }
}
